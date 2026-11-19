package bot.Template;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.ArrayList;
import java.util.List;

//Если честно, так как это тестовый шаблон, и технологии тут будут тестовые, так что может и не
//работать, ну короче тут будет основная работа бота, и тут будет впервые применена именно вариация с
//многопоточностью

@Component
public class UpdateConsumer implements LongPollingUpdateConsumer {
    private final UpdateProcessor updateProcessor;
    //токен бота нужно вписать в application.properties
    public UpdateConsumer(UpdateProcessor updateProcessor) {
        this.updateProcessor = updateProcessor;
        // this.yourService = yourService;
    }
    @Override
    public void consume(List<Update> updates) {
        updates.forEach(updateProcessor::process);
    }
}
